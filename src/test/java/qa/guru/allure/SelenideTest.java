package qa.guru.allure;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static org.openqa.selenium.By.linkText;

public class SelenideTest extends TestBase {

    @Test
    public void testIssueSearch() {


        $(".search-input").click();
        $("#query-builder-test").sendKeys("t5582871-svg/lesson-8-Allure-Reports");
        $("#query-builder-test").submit();

        $(linkText("t5582871-svg/lesson-8-Allure-Reports")).click();
        $("#issues-tab").click();
        $(withText("#1")).should(Condition.exist);
    }

}
