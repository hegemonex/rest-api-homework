package com.example.api.github.repos;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;

@Endpoint(url = "${api.github_api_url}/users/${username}/repos",
        methodType = HttpMethodType.GET)
@ResponseTemplatePath(path = "api/github/repos/rs_list_repos.json")
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)
public class GetUserReposMethod extends AbstractApiMethodV2 {

    public GetUserReposMethod(String username) {
        replaceUrlPlaceholder("api.github_api_url", "https://api.github.com");
        replaceUrlPlaceholder("username", username);
        setHeader("User-Agent", "Carina-GitHub-Tests");

        String token = System.getProperty("github_token", "");
        if (token != null && !token.isEmpty()) {
            setHeader("Authorization", "Bearer " + token);
        }
    }

    public GetUserReposMethod withPagination(int perPage, String sort) {
        addParameter("per_page", String.valueOf(perPage));
        addParameterIfNotNull("sort", sort);
        return this;
    }
}