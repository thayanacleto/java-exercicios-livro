class Test {
    public static void main(String[] args) {
        int x = 0; 
        int y = 0; 
        while (x < 5) {
            x = x + 1; //1 // 2 + 1 = 3 4 + 1 = 5
            y = y + x; //0+1 = 1 + 3 = 4 + 5 = 9 
            System.out.println(x + "" + y + "");// 1 1   // 3 4   // 5 9 
            x = x + 1; // 1 + 1 = 2     3 + 1 = 4  5 + 1 = 6 > 5 loop 

        }
    }    
}
