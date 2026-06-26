package com.example.api.github.issues;

import com.example.api.github.GitHubConfig;
import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpResponseStatusType;
import com.zebrunner.carina.api.http.HttpMethodType;

@Endpoint(url = "${api.github_api_url}/repos/${owner}/${repo}/issues",
        methodType = HttpMethodType.GET)
@ResponseTemplatePath(path = "api/github/issues/rs_get_issues.json")
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)
public class GetIssuesMethod extends AbstractApiMethodV2 {

    public GetIssuesMethod(String owner, String repo) {
        replaceUrlPlaceholder("api.github_api_url", "https://api.github.com");
        replaceUrlPlaceholder("owner", owner);
        replaceUrlPlaceholder("repo", repo);
        setHeader("User-Agent", "Carina-GitHub-Tests");
    }
}