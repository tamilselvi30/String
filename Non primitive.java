class NonPrimitiveTypes {
    public static void main(String[] args) {
        String name = "Tamil Selvi";
        int[] marks = {85, 90, 78};
        class Student {
    int id;
    String name;
}
        Student s = new Student();
        s.id = 101;
        s.name = "Arun";
        System.out.println("String  : " + name);
        System.out.print("Array     : ");
        for(int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();
        System.out.println("Object ID   : " + s.id);
        System.out.println("Object Name : " + s.name);
    }
}