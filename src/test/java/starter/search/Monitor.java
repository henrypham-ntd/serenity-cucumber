package starter.search;

import net.serenitybdd.screenplay.targets.Target;

public class Monitor {
    public static Target MONITOR = Target.the("Monitor options").locatedBy("//a[@onclick and text()='Monitors']");
    public static Target MONITORS_NAME = Target.the("List monitor").locatedBy("//a[@class='hrefch']");
}
