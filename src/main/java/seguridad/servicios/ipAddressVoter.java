package seguridad.servicios;

import java.util.Collection;
import org.springframework.security.access.AccessDecisionVoter;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.WebAuthenticationDetails;

public class ipAddressVoter implements AccessDecisionVoter {

    public static final String IP_PREFIX = "IP_";
    public static final String IP_LOCAL_HOST = "IP_LOCAL_HOST";
    //   int ACCESS_GRANTED = 1;
    //   int ACCESS_ABSTAIN = 0;
    //   int ACCESS_DENIED = -1;

    public boolean supports(ConfigAttribute attribute) {

        return attribute.getAttribute() != null && attribute.getAttribute().startsWith(IP_PREFIX);

    }

    public boolean supports(Class clazz) {

        return true;
    }

    public int vote(Authentication authentication, Object object,
            Collection<ConfigAttribute> config) {
        int result = ACCESS_GRANTED;

        if (!(authentication.getDetails() instanceof WebAuthenticationDetails)) {
            return ACCESS_DENIED;
        }

        WebAuthenticationDetails details = (WebAuthenticationDetails) authentication.getDetails();
        String address = details.getRemoteAddress();
        result = ACCESS_ABSTAIN;
        for (Object element : config.toArray()) {
            ConfigAttribute attribute = (ConfigAttribute) element;
            if (this.supports(attribute)) {
                result = ACCESS_DENIED;
                if (IP_LOCAL_HOST.equals(attribute.getAttribute())) {
                    if (address.equals("127.0.0.1")) {
                        return ACCESS_DENIED;
                    }
                }
            }
        }
        return -1;
    }
}