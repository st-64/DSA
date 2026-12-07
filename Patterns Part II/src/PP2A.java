public class PP2A {
    public static void main(String[] args) {
//        hollow_rectangle(4, 5); //Hollow rectangle Pattern
//        inverted_rotated_half_pyramid(4); ////inverted rotated half pyramid
//        inverted_half_pyramid_withNumbers(5); //inverted half pyramid with Numbers
//        floyd_triangle(5); // Floyd's Triangle
//        OddEvenTriangle_0_1(5); // 0_1 Pattern
//        butterfly_pattern(4); // Butterfly Pattern
//        solidRhombus(5); // solid Rhombus
//        hollowRhombus(5); // Hollow Rhombus
        diamondPattern(4);


    }

    //Hollow rectangle Pattern
    public static void hollow_rectangle (int totRows, int totCols) {
        //outer loop
        for (int i = 1; i <= totRows; i++) {
            //inner loop
            for (int j = 1; j <= totCols; j++) {
                //cell - (i, j)
                if (i == 1 || i == totRows || j == 1 || j == totCols) {
                    //Boundary cells
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    //inverted rotated half pyramid
    public static void inverted_rotated_half_pyramid (int n) {
        //outer loop
        for (int i=1; i<=n; i++) {
            //Spaces
            for (int j=1; j<=n-i; j++) {
                System.out.print(" ");
            }
            for (int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    //inverted half pyramid with Numbers
    public static void inverted_half_pyramid_withNumbers(int n) {
        for (int i=1; i<=n; i++) {
            for (int j=1; j<=n-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Floyd's Triangle
    public static void floyd_triangle (int n) {
        //outer loop
        int counter = 1;
        for (int i=1; i<=n; i++) {
            //inner loop - how many times will counter be printed
            for (int j=1; j<=i; j++) {
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void OddEvenTriangle_0_1 (int n) {
        for (int i=1; i<=n; i++) {
            for (int j=1; j<=i; j++) {
                if ((i+j) % 2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
    public static void butterfly_pattern (int n) {
        //1st Half
        for (int i=1; i<=n; i++) {
            //Stars - i
            for (int j=1; j<=i; j++) {
                System.out.print("*");
            }

            //Spaces - 2*(n-i)
            for (int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }

            //Stars - i
            for (int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //2nd Half
        for (int i=n; i>=1; i--) {
            //Stars - i
            for (int j=1; j<=i; j++) {
                System.out.print("*");
            }

            //Spaces - 2*(n-i)
            for (int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }

            //Stars - i
            for (int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void solidRhombus(int n) {
        //outer loop
        for (int i = 1; i <= n ; i++) {
            for (int j = 1; j <= n-i ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n ; j++) {

                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void hollowRhombus(int n) {
        //outer loop
        for (int i = 1; i <= n ; i++) {
            //Spaces
            for (int j = 1; j <= n-i ; j++) {
                System.out.print(" ");
            }

            //Stars
            for (int j = 1; j <= n ; j++) {
                //cell - (i, j)
                if (i == 1 || i == n || j == 1 || j == n) {
                    //Boundary cells
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void diamondPattern (int n) {
        //1st Half
        for (int i = 1; i <= n; i++) {
            //Spaces
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            //Stars
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("*");
            }

            //Next Line
            System.out.println();
        }

        //2nd Half
        for (int i = n; i >= 1; i--) {
            //Spaces
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            //Stars
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("*");
            }

            //Next Line
            System.out.println();
        }
    }

}