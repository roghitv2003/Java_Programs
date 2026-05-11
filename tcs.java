import java.util.*;
class tcs {
 public static void main(String[] args) {
//         String s = "abcabcbb";

//         Set<Character> set = new HashSet<>();
//         int left = 0, max = 0;

//         for(int right = 0; right < s.length(); right++){
//             while(set.contains(s.charAt(right))){
//                 set.remove(s.charAt(left));
//                 left++;
//             }
//             set.add(s.charAt(right));
//             max = Math.max(max, right - left + 1);
//         }

//         System.out.println("Length: " + max);




        Scanner sc = new Scanner(System.in);
        
        long N = sc.nextLong();
        
        double happy = N;
        double sad = 0;

        for (int i = 0; i < 4; i++) {
            double newHappy = 0.3 * happy + 0.5 * sad;
            double newSad = 0.7 * happy + 0.5 * sad;

            happy = newHappy;
            sad = newSad;
        }

        // Convert to integers (floor)
        System.out.println((long)happy + " " + (long)sad);
    



     }
}



