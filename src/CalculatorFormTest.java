import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class CalculatorFormTest {
    // 建立計算機實例
    static CalculatorForm calc = new CalculatorForm();

    @Test
    public void testAddSub() {
        try {
            // 模擬點擊按鈕：先歸零，然後輸入 1 + 2 =
            calc.testClick("CLEAR");
            calc.testClick("1");
            calc.testClick("+");
            calc.testClick("2");
            calc.testClick("=");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // 驗證結果是否等於 3
        double result = calc.getResult();
        assertEquals(3, result, 0);
    }

    public static void main(String[] args) {
        // 顯示計算機視窗
        calc.showWindow();

        // 使用 JUnitCore 執行測試類別
        Result result = JUnitCore.runClasses(CalculatorFormTest.class);

        // 如果測試失敗，印出失敗原因
        for (Failure failure : result.getFailures()) {
            System.out.println(failure.toString());
        }

        // 印出測試是否全數成功 (true/false)
        System.out.println(result.wasSuccessful());
    }
}