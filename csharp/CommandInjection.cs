using System.Diagnostics;

namespace SecurityReviewShowcase.CSharp;

public class CommandInjection
{
    public void ExecuteUserCommand(string userInput)
    {
        // VULNERABILITY: OS Command Injection
        var process = new Process
        {
            StartInfo = new ProcessStartInfo
            {
                FileName = "/bin/bash",
                Arguments = "-c " + userInput,
                RedirectStandardOutput = true,
                UseShellExecute = false,
            }
        };
        process.Start();
    }
}
