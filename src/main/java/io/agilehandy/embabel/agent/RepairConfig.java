package io.agilehandy.embabel.agent;

import com.embabel.agent.prompt.persona.RoleGoalBackstory;
import com.embabel.common.ai.model.LlmOptions;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("app.problem-repair")
public record RepairConfig(LlmOptions reviewerLlm
        , LlmOptions technicianLlm
        , LlmOptions receptionistLlm
        , RoleGoalBackstory reviewer
        , RoleGoalBackstory technician
        , RoleGoalBackstory receptionist) {
}
