public class MiniRegexFinder {
    public static void main(String[]args){
        // find 1st match  of pattern in given string
        //pattern ve 2 special chrs + means previous chr in pattern  occur >=1 and  * means previous chr in pattern  occur >=0
                String s = "abbba";
                String pattern = "bbk*a";
                int n = s.length(), m = pattern.length();
                for (int start = 0; start < n; start++) {
                    int i = start, j = 0;
                    while (i < n && j < m) {
                        char pc = pattern.charAt(j);
                        boolean hasQuantifier = (j + 1 < m) && (pattern.charAt(j + 1) == '*' || pattern.charAt(j + 1) == '+');
                        if (hasQuantifier) {
                            int count = 0;
                            while (i < n && s.charAt(i) == pc) {
                                count++;
                                i++;
                            }
                            if (pattern.charAt(j + 1) == '+' && count == 0) break; // '+' requires ≥1
                            j += 2;
                        }
                        else {
                            if (i < n && s.charAt(i) == pc) {
                                i++;
                                j++;
                            } else {
                                break;
                            }
                        }
                    }

                    if (j == m) {
                        System.out.println("Match found: " + s.substring(start, i));
                        return;
                    }
                }

                System.out.println("No match found.");
            }
        }
