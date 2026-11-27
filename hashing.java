import java.util.HashMap;

class hashing{
    public static void main(String[] args){
        //number hashing
        int hash[] = new int[13];
        int arr[] = {1,2,3,1,2,1};

        for(int i=0; i<arr.length; i++){
            hash[arr[i]]++;
        }

        System.out.println("Number Hashing");
        System.out.println(hash[2]);
        System.out.println(hash[3]);
        System.out.println(hash[1]);
        System.out.println(hash[11]);

        //character hashing - 'a-z'
        int hash1[] = new int[26];
        String s = "abcdacdfg";

        for(int i=0; i<s.length(); i++){
            hash1[s.charAt(i)-'a']++;
        }

        System.out.println("Character Hashing 26 characters");
        System.out.println(hash1[s.charAt(0)-'a']); //a
        System.out.println(hash1[s.charAt(2)-'a']); //c
        System.out.println(hash1[s.charAt(3)-'a']); //d
        System.out.println(hash1[s.charAt(7)-'a']); //f

        //character hashing - 'a-zA-z'
        int hash2[] = new int[256];
        String s1 = "abcdacdfg";

        for(int i=0; i<s1.length(); i++){
            hash2[s1.charAt(i)]++; //auto converts (character) itself into ASCII or integer value
        }

        System.out.println("Character Hashing 256 characters");
        System.out.println(hash2[s.charAt(0)]); //a
        System.out.println(hash2[s.charAt(2)]); //c
        System.out.println(hash2[s.charAt(3)]); //d
        System.out.println(hash2[s.charAt(7)]); //f

        //Using HashMap
        //number
        HashMap<Integer, Integer> hm = new HashMap<>(); //stores values in sorted order

        for(int i=0; i<arr.length; i++){
            hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
        }

        System.out.println(hm);

        //character
        HashMap<Character, Integer> hm1 = new HashMap<>(); //stores values in sorted order

        for(int i=0; i<s.length(); i++){
            hm1.put(s.charAt(i), hm1.getOrDefault(s.charAt(i), 0)+1);
        }

        System.out.println(hm1);
    }
}