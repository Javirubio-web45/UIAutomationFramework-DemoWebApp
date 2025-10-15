package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Edge implements Browser{
    @Override
    public WebDriver setBrowser(){
        return new EdgeDriver();
    }
}
