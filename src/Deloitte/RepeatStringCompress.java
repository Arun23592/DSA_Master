package Deloitte;

public class RepeatStringCompress {


    public static String compressMore(String input){

        StringBuilder result = new StringBuilder();
        int count = 1;

        char currentChar = input.charAt(0);

        //Track the current count
        for(int i=1; i<input.length(); i++){
            if(input.charAt(i) == currentChar){
                count++;
            }else {
                appendRun(result, currentChar, count);
                currentChar = input.charAt(i);
                count = 1;
            }
        }

        appendRun(result, currentChar, count);

        return result.toString();
    }


    public static void appendRun(StringBuilder result, char ch, int count){
        if(count > 2){
            result.append(ch).append(count);
        }else {
            for (int j=0; j<count; j++){
                result.append(ch);
            }
        }
    }


    public static void main(String[] args){
        String input = "aaabbcc";
        String output = compressMore(input);
        System.out.println(output);


    }
}
