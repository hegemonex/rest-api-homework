package com.example.api.github.search;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;

@Endpoint(
        url = "${config.github_api_url}/search/repositories",
        methodType = HttpMethodType.GET
)
@ResponseTemplatePath(path = "api/github/search/rs_search_repos.json")
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)
public class SearchRepositoriesMethod extends AbstractApiMethodV2 {

    public SearchRepositoriesMethod(String query) {
        setHeader("User-Agent", "Carina-GitHub-Tests");

        addParameter("q", query);

        String token = System.getProperty("github_token", "");
        if (token != null && !token.isEmpty()) {
            setHeader("Authorization", "Bearer " + token);
        }
    }

    public SearchRepositoriesMethod withSort(String sort, String order) {
        addParameterIfNotNull("sort", sort);
        addParameterIfNotNull("order", order);
        return this;
    }

    public SearchRepositoriesMethod withPerPage(int perPage) {
        addParameter("per_page", String.valueOf(perPage));
        return this;
    }
}