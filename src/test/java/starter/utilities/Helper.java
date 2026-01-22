package starter.utilities;

import net.serenitybdd.core.steps.UIInteractions;
import net.serenitybdd.screenplay.targets.Target;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Helper extends UIInteractions {
    Logger logger = LoggerFactory.getLogger(UIInteractions.class);

    public void getText(Target target){
        logger.debug("Get text from " + target);

    }
}
