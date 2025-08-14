class validString {
    public static void  main(String args[]) {
        String s="([)";
        String valid = "true";
        if (s.contains("(")) {
            if (!s.contains(")")) {
                valid = "false";

            }

        }
        if (s.contains("{")) {
            if (!s.contains("}")) {
                valid = "false";

            }
        }
        if (s.contains("[")) {
            if (!s.contains("]")) {
                valid = "false";

            }
            System.out.println(valid);

        }
        System.out.println(valid);
    }
}