public class jumpstatement {
    static void main(String[] args) {
        int i = 1;
        while (i <= 10) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
            i++;
        }
    }
}
//           BREAK
//    static void main(String[] args) {
//        int i = 1;
//        while (i <= 10) {
//            if (i == 5) {
//                break;
//            }
//            System.out.println(i);
//            i++;
//        }
//    }
//}
//        1
//        2
//        3
//        4

