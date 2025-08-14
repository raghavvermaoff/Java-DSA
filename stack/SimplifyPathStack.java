import java.util.Stack;


public class SimplifyPathStack {
    public static String path(String inputpath){
        Stack<String> stack = new Stack<>();
        String[] parts = inputpath.split("/");
        StringBuilder result = new StringBuilder();

    
        for (int i = 0; i < parts.length; i++) {
            if (parts[i].equals("") || parts[i].equals(".")) {
                continue;
            }
            else if (parts[i].equals("..")) {
                if (!stack.empty()) {
                    stack.pop();
                }
            }
            else {
                stack.push(parts[i]);
            }
        }

        if (stack.isEmpty()) {
                return "/";
        }
        for (String dir : stack) {
            result.append("/").append(dir);
        }
        return result.toString();

    }

    public static void main(String[] args) {
        String inputpath =  "/home/./user/../docs/";
        System.out.println(path(inputpath));
    }
}

