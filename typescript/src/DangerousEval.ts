export class DangerousEval {
    public executeDynamic(code: string) {
        // VULNERABILITY: Insecure use of eval()
        return eval(code);
    }
    
    public executeFunction(code: string) {
        // VULNERABILITY: Insecure use of new Function()
        return new Function(code)();
    }
}
