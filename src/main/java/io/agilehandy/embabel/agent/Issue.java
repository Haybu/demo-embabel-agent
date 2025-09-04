package io.agilehandy.embabel.agent;

import com.embabel.common.ai.prompt.PromptContributor;
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

@JsonClassDescription("Home issue to repair")
public record Issue(
        @JsonPropertyDescription("Description of the issue")
        String description,
        @JsonPropertyDescription("Date when the issue was reported")
        LocalDate date,
        @JsonPropertyDescription("Type of the issue")
        IssueType type
) implements PromptContributor  {

    @NotNull
    @Override
    public String contribution() {
        return "Issue Information:\ndescription: " + description + "\nIssue Type: " + type
                + "\nIssue Reported Date: " + date;
    }
}
