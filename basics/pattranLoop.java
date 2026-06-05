package basics;
public class pattranLoop {
    
    public static void main(String[] args) {
        int row = 78;
       int coln = 5;
     
    //    for(int i = 1 ; i<=row;i++){
    //     for(int j = 1; j<=coln ; j++){
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    //    }
    // for(int i = 1 ; i<=row ; i++){

    //     for(int j = 1;j<=coln ; j++ ){
         
    //         if(i ==1 || j==1 || j== coln || i == row){
    //            System.out.print(" * ");
    //         }
    //         else{
    //             System.out.print("   ");
    //         }
    //     }System.out.println();
    // }
    // for(int i = 1 ; i<=row ;i++){
    //     for(int j = 1 ; j<=i ; j++){
    //         System.out.print(" * ");
    //     }
    //     System.out.println();
    // }

    // for(int i =row; i>=1 ;i--){
    //    for(int j =1 ; j<=i;j++){
    //     System.out.print(" * ");
    //    }
    //    System.out.println();
    // }

    // for(int i = 1 ; i<=row ; i++){
    //             //space
    //     for(int j=1; j<=(row-i); j++ ){
    //         System.out.print("   ");
    //     }
    //     //star
    //     for(int j=1; j<=i ; j++){
    //         System.err.print(" * ");
    //     }

    //     System.out.println(); 
    // }
   
//    for(int i = 1  ; i <= n ;i++){

//     for(int j = 1 ; j<=i ; j++){
//         System.out.print(j+" ");
//     }
//     System.out.println();
//    }
    // for(int i = n; i>=1;i--){
    //     for(int j = 1 ; j<=i ; j++){
    //         System.out.print(j+" ");
    //     }
    //     System.out.println();
    // }
    
int number = 1; 
    // for(int i = 1 ; i<=n ; i++){
    //    for(int  j = 1; j<=i ; j++){
    //          System.out.print(number + " ");
    //          number++;
    //    }
       
    //    System.out.println();
    // }
    // for(int i = 1; i <=n ;i++){

    //     for(int j = 1; j<=i; j++){

    //       if((i+j)%2==0){
    //         System.out.print(1+" ");
    //       }else{
    //         System.out.print(0+" ");
    //       }

    //     }
    //       System.out.println();
    // }
// for(int i = 1 ; i<=n ; i++){
//     //    space
//     for(int j = 1 ; j<=n-i ; j++){
//           System.out.print("   ");
//         }
//         // star
//         for(int j=1 ;j<=n;j++){
//           System.out.print(" * ");
//         }
//         System.out.println();
//     }
//  int n =5;
// for(int i = 1; i<=n ; i++){
// //    space
//     for(int j = 1 ; j<=n/2; j++){
//           System.out.print("   ");
//         }

//     for(int j = 1 ; j<=i; j++){
//         System.out.print(i);
//     }
//     System.out.println();
// }
// for(int i = 1; i<=n;i++){
//     //space
//     for(int j =1 ; j<=n-i;j++ ){
//         System.out.print(" ");
//     }
//     for(int j=2;j<=i;j++){
//         System.out.print(j);
//     }
//     for(int j = 1; j<=i ;j++){
//         System.out.print(j);
//     }
//     System.out.println();
// }

// for( int i =1 ; i<=n ; i++){
//     // upper part
//     for(int j= 1 ; j<=i ; j++){
//         System.out.print("*");
//     }
//     int space = 2* (n-i);
//     for(int j= 1;j<=space;j++){
//         System.out.print(" ");
//     }
//     for(int j =1; j<=i;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }
// for( int i =1 ; i<=n ; i++){
//     // upper part
//     for(int j= 1 ; j<=i ; j++){
//        if (j==i || j==1) {
//          System.out.print("*");
//        }
//        else{
//         System.out.print(" ");
//        }
//     }

//     int space = 2* (n-i);
//     for(int j= 1;j<=space;j++){
//         System.out.print(" ");
//     }

//     for(int j =1; j<=i;j++){
//        if (j==1||j==i) {
//          System.out.print("*");
//        }
//        else{
//         System.out.print(" ");
//        }
//     }
//     System.out.println();
// }
//   for(int i=n ;i>=1;i--){
//     //lower part
//       for(int j=1; j<=i;j++){
//         if (j==1 || j==i) {
//             System.out.print("*");
//         }else{
//             System.out.print(" ");
//         }
//       }

//       int space = 2*(n-i);
//       for(int j =1;j<=space;j++){
//         System.out.print(" ");
//       }

//  for(int j= 1; j<=i;j++){
//    if (j==1 || j==i) {
//      System.out.print("*");
//    }
//    else{
//     System.out.print(" ");
//    }
//  }
//  System.out.println();
//   }  

// for(int i=1;i<=n;i++){
//     // space 
//     for(int j=1 ;j<=(n-i);j++ ){
//       System.out.print(" "+" ");
//     }
//     for(int j=1;j<=n;j++){
//         if(i==1 || j==1 || i==n || j==n){
//             System.out.print("*"+" ");
//         }
//         else{
//             System.out.print(" "+" ");
//         }
//     }System.out.println();
// }
// for(int i =1; i<=n;i++){
//     for(int j= 1; j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j= 1; j<=i;j++){
//         System.out.print(j+" ");
//     }
//     System.out.println();
// }

// int n=4;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-i+1;j++){
//         System.out.print(i);
//     }
//     System.out.println();
// }

// int n =7;
// for(int i =0; i<n; i++){
//     for(int space = 0 ; space <=n-i ; space++){
//         System.out.print(" ");
//     }
//     int num =1;
//     for(int j = 0; j<=i;j++){
//      System.out.print(num+" ");
//      num = num * (i-j)/(j+1);
//     }
//     System.out.println();
// }
// Print Inverted Half Pyramid.
int a = 100;
for(int i = 1 ;i<=a;i++){
    for(int j=1; j<=a-i+1;j++){
        System.out.print(i +" ");
    }
    System.out.println();
}
}

    }


