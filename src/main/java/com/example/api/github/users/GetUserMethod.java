package com.example.api.github.users;

import com.example.api.github.GitHubConfig;
import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;

@Endpoint(url = "${api.github_api_url}/users/${username}", methodType = HttpMethodType.GET)
@ResponseTemplatePath(path = "api/github/users/rs_get_user.json")
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)
public class GetUserMethod extends AbstractApiMethodV2 {

    public GetUserMethod(String username) {
        replaceUrlPlaceholder("api.github_api_url", "https://api.github.com");
        replaceUrlPlaceholder("username", username);
        setHeader("User-Agent", "Carina-GitHub-Tests");
    }
}
