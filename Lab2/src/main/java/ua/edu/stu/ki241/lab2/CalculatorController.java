
package ua.edu.stu.ki241.lab2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping(value = "/", produces = "text/html; charset=UTF-8")
    @ResponseBody
    public String home() {
        return """
            <!DOCTYPE html>
            <html lang="ru">
            <head>
                <meta charset="UTF-8">
                <title>Веб-калькулятор</title>
            </head>
            <body>
                <h1>Веб-калькулятор</h1>
                <form action="/calculate" method="post">
                    <input type="text" name="expression"
                           placeholder="Например: 2+2*2" required>
                    <button type="submit">Вычислить</button>
                </form>
            </body>
            </html>
            """;
    }

    @PostMapping(value = "/calculate", produces = "text/html; charset=UTF-8")
    @ResponseBody
    public String calculate(@RequestParam String expression) {
        try {
            double result = calculatorService.calculate(expression);
            return "<h1>Результат: " + result +
                   "</h1><a href='/'>Назад</a>";
        } catch (Exception e) {
            return "<h1>Ошибка в выражении</h1><a href='/'>Назад</a>";
        }
    }
}
