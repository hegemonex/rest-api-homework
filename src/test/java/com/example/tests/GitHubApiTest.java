package com.example.tests;

import com.example.api.github.gists.GetPublicGistsMethod;
import com.example.api.github.ratelimit.GetRateLimitMethod;
import com.example.api.github.repos.GetUserReposMethod;
import com.example.api.github.search.SearchRepositoriesMethod;
import com.example.api.github.users.GetUserMethod;

import com.zebrunner.carina.api.http.HttpResponseStatusType;
import com.zebrunner.carina.api.apitools.validation.JsonCompareKeywords;

import io.restassured.response.Response;
import org.skyscreamer.jsonassert.JSONCompareMode;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GitHubApiTest {

    @BeforeClass
    public void setup() {
        System.setProperty("config.env.github_api_url", "https://api.github.com");
    }

    @Test
    public void testGetKnownUser() {
        GetUserMethod api = new GetUserMethod("octocat");

        api.addProperty("expected_login", "octocat");
        api.addProperty("expected_type", "User");

        api.callAPIExpectSuccess();
        api.validateResponse();
    }

    @Test
    public void testGetNonExistentUser() {
        GetUserMethod api = new GetUserMethod("this-user-does-not-exist-999999");

        api.expectResponseStatus(HttpResponseStatusType.NOT_FOUND_404);
        Response rs = api.callAPI();

        Assert.assertTrue(rs.asString().contains("Not Found"));
    }

    @Test
    public void testGetUserRepos() {
        GetUserReposMethod api = new GetUserReposMethod("octocat");
        api.withPagination(10, "updated");

        api.callAPIExpectSuccess();
        api.validateResponse(JSONCompareMode.STRICT,
                JsonCompareKeywords.ARRAY_CONTAINS.getKey());

        Response rs = api.callAPI();
        Assert.assertTrue(rs.jsonPath().getList("$").size() > 0);
    }

    @Test
    public void testGetReposForNonExistentUser() {
        GetUserReposMethod api =
                new GetUserReposMethod("no-such-user-999999");

        api.expectResponseStatus(HttpResponseStatusType.NOT_FOUND_404);
        Response rs = api.callAPI();

        Assert.assertTrue(rs.asString().contains("Not Found"));
    }

    @Test(description = "[NEGATIVE] GET /users/{username}/repos – invalid sort is silently ignored, returns 200")
    public void testGetReposInvalidSortParam() {
        GetUserReposMethod api = new GetUserReposMethod("octocat");
        api.withPagination(5, "INVALID_SORT_VALUE");
        api.callAPIExpectSuccess();  // 200, not 422
    }

    @Test
    public void testGetPublicGists() {
        GetPublicGistsMethod api = new GetPublicGistsMethod();
        api.withPerPage(5);

        api.callAPIExpectSuccess();
        api.validateResponse(JSONCompareMode.STRICT,
                JsonCompareKeywords.ARRAY_CONTAINS.getKey());

        Response rs = api.callAPI();
        Assert.assertTrue(rs.jsonPath().getList("$").size() > 0);
    }

    @Test
    public void testPublicGistIdFormat() {
        GetPublicGistsMethod api = new GetPublicGistsMethod();
        api.withPerPage(3);

        api.callAPIExpectSuccess();

        Response rs = api.callAPI();
        String firstId = rs.jsonPath().getString("[0].id");

        Assert.assertNotNull(firstId);
        Assert.assertTrue(firstId.matches("[a-z0-9]+"));
    }

    @Test
    public void testSearchRepositoriesKnownQuery() {
        SearchRepositoriesMethod api =
                new SearchRepositoriesMethod("tetris");

        api.withSort("stars", "desc").withPerPage(1);

        api.callAPIExpectSuccess();
        api.validateResponse();

        Response rs = api.callAPI();
        Assert.assertTrue(rs.jsonPath().getInt("total_count") >= 1);
    }

    @Test
    public void testSearchRepositoriesEmptyQuery() {
        SearchRepositoriesMethod api = new SearchRepositoriesMethod("");

        api.expectResponseStatus(HttpResponseStatusType.UNPROCESSABLE_ENTITY_422);
        api.callAPI();
    }

    @Test(description = "[NEGATIVE] GET /search/repositories – invalid sort is silently ignored, returns 200")
    public void testSearchRepositoriesInvalidSort() {
        SearchRepositoriesMethod api = new SearchRepositoriesMethod("java");
        api.withSort("BADVALUE", "desc");
        api.callAPIExpectSuccess();  // 200, not 422
    }

    @Test
    public void testGetRateLimit() {
        GetRateLimitMethod api = new GetRateLimitMethod();

        api.callAPIExpectSuccess();
        api.validateResponse();
    }

    @Test
    public void testRateLimitConservation() {
        GetRateLimitMethod api = new GetRateLimitMethod();
        Response rs = api.callAPI();

        int limit = rs.jsonPath().getInt("resources.core.limit");
        int used = rs.jsonPath().getInt("resources.core.used");
        int remaining = rs.jsonPath().getInt("resources.core.remaining");

        Assert.assertEquals(used + remaining, limit);
    }
}