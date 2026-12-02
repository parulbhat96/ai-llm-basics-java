package ai;

import java.time.LocalDate;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AgentOfflineTest {

    @Test
    public void calculatorSubtracts() {
        Assert.assertEquals(Tools.calculator("2500 - 1999"), "501");
    }

    @Test
    public void calculatorRejectsText() {
        Assert.assertTrue(Tools.calculator("2500 minus abc").startsWith("ERROR"));
    }

    @Test
    public void calculatorRejectsDivisionByZero() {
        Assert.assertEquals(Tools.calculator("5 / 0"), "ERROR: division by zero");
    }

    @Test
    public void currentDateContainsThisYear() {
        Assert.assertTrue(Tools.currentDate().contains(String.valueOf(LocalDate.now().getYear())));
    }

    @Test
    public void parserReadsJsonInsideCodeFence() {
        FaqAgent.Decision d = FaqAgent.parseDecision("```json\n{\"tool\": \"calculator\", \"input\": \"2 + 2\"}\n```");
        Assert.assertEquals(d.tool(), "calculator");
        Assert.assertEquals(d.input(), "2 + 2");
    }

    @Test
    public void parserRejectsUnknownTool() {
        FaqAgent.Decision d = FaqAgent.parseDecision("{\"tool\": \"delete_all_orders\", \"input\": \"\"}");
        Assert.assertEquals(d.tool(), "none");
    }

    @Test
    public void parserSurvivesGarbage() {
        Assert.assertEquals(FaqAgent.parseDecision("sorry, I cannot do that").tool(), "none");
    }
}