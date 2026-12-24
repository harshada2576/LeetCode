

    static boolean isAnagram(String a, String b) {
        if(a.length() != b.length())
            return false;
            a = a.toLowerCase();
    b = b.toLowerCase();

    // Convert to char arrays
    char[] arrA = a.toCharArray();
    char[] arrB = b.toCharArray();

    // Sort both arrays
    java.util.Arrays.sort(arrA);
    java.util.Arrays.sort(arrB);

    // Compare sorted arrays
    return java.util.Arrays.equals(arrA, arrB);

            

    }

