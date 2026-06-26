package com.example.api.github.gists;

import com.example.api.github.GitHubConfig;
import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;

@Endpoint(url = "${api.github_api_url}/gists/public",
        methodType = HttpMethodType.GET)
@ResponseTemplatePath(path = "api/github/gists/rs_public_gists.json")
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)
public class GetPublicGistsMethod extends AbstractApiMethodV2 {

    public GetPublicGistsMethod() {
        replaceUrlPlaceholder("api.github_api_url", "https://api.github.com");
        setHeader("User-Agent", "Carina-GitHub-Tests");

        String token = System.getProperty("github_token", "");
        if (token != null && !token.isEmpty()) {
            setHeader("Authorization", "Bearer " + token);
        }
    }

    public GetPublicGistsMethod withPerPage(int perPage) {
        addParameter("per_page", String.valueOf(perPage));
        return this;
    }
}