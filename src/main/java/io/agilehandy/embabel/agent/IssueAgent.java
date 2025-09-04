package io.agilehandy.embabel.agent;

import com.embabel.agent.api.annotation.AchievesGoal;
import com.embabel.agent.api.annotation.Action;
import com.embabel.agent.api.annotation.Agent;
import com.embabel.agent.api.annotation.WaitFor;
import com.embabel.agent.api.common.OperationContext;

@Agent(name="IssueAgent", description = "Home Issue AI Agent")
public record IssueAgent (RepairConfig repairConfig) {

    //@Action
    public Customer reception(OperationContext context) {
        /**
        String prompt = """
            Please wait and collect the following customer information:
            - Full name
            - Contact phone number
            - Home address
            - Email address
            - Description of the issue they are experiencing
            - Preferred appointment time/date
            - Any urgent concerns or safety issues
            Create a Customer object with all the collected information.
            """;
        return context.ai()
                .withLlm(repairConfig.receptionistLlm())
                .withPromptElements(repairConfig.receptionist())
                .createObject(prompt, Customer.class);
        **/
         return WaitFor.formSubmission(
                "Please provide your information:",
                Customer.class);
    }


    @AchievesGoal(
            description = "Customer information is collected"
    )
    @Action
    public void review(Customer customer, Issue issue, OperationContext context) {
        System.out.println(customer);
    }


}
