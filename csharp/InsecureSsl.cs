using System.Net.Security;
using System.Security.Cryptography.X509Certificates;

namespace SecurityReviewShowcase.CSharp;

public class InsecureSsl
{
    public void DisableSslValidation()
    {
        // VULNERABILITY: Disabling SSL certificate validation
        System.Net.ServicePointManager.ServerCertificateValidationCallback = 
            (sender, certificate, chain, sslPolicyErrors) => true;
    }
}
