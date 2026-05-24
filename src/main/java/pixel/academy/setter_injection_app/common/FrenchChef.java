package pixel.academy.setter_injection_app.common;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class FrenchChef implements Chef{

    //constructor
    public FrenchChef() {
        System.out.println("In constructor" + getClass().getSimpleName());
    }

    @Override
    public String getDailyRecipe() {
        return "Tarte aux pommes";
    }
}
