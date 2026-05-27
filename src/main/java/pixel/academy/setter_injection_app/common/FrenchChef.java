package pixel.academy.setter_injection_app.common;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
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
