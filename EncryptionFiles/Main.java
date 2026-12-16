class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    char[] sub = new char[47];
    // number row 
    sub[0] = '`';
    sub[1] = '1';
    sub[2] = '2';
    sub[3] = '3';
    sub[4] = '4';
    sub[5] = '5';
    sub[6] = '6';
    sub[7] = '7';
    sub[8] = '8';
    sub[9] = '9';
    sub[10] = '0';
    sub[11] = '-';
    sub[12] = '=';

    // top letter row
    sub[13] = 'q';
    sub[14] = 'w';
    sub[15] = 'e';
    sub[16] = 'r';
    sub[17] = 't';
    sub[18] = 'y';
    sub[19] = 'u';
    sub[20] = 'i';
    sub[21] = 'o';
    sub[22] = 'p';
    sub[23] = '[';
    sub[24] = ']';
    sub[25] = '\\'; // it shows something weird when i use single \

    // middle row
    sub[26] = 'a';
    sub[27] = 's';
    sub[28] = 'd';
    sub[29] = 'f';
    sub[30] = 'g';
    sub[31] = 'h';
    sub[32] = 'j';
    sub[33] = 'k';
    sub[34] = 'l';
    sub[35] = ';';
    sub[36] = '\'';

    // bottom row
    sub[37] = 'z';
    sub[38] = 'x';
    sub[39] = 'c';
    sub[40] = 'v';
    sub[41] = 'b';
    sub[42] = 'n';
    sub[43] = 'm';
    sub[44] = ',';
    sub[45] = '.';
    sub[46] = '/';

    // shift by 2 in keyboard layout
    char[] sub2 = new char[47];
    // number row 
    sub2[0] = '2';
    sub2[1] = '3';
    sub2[2] = '4';
    sub2[3] = '5';
    sub2[4] = '6';
    sub2[5] = '7';
    sub2[6] = '8';
    sub2[7] = '9';
    sub2[8] = '0';
    sub2[9] = '-';
    sub2[10] = '=';
    sub2[11] = '`';
    sub2[12] = '1';

    // top row
    sub2[13] = 'e';
    sub2[14] = 'r';
    sub2[15] = 't';
    sub2[16] = 'y';
    sub2[17] = 'u';
    sub2[18] = 'i';
    sub2[19] = 'o';
    sub2[20] = 'p';
    sub2[21] = '[';
    sub2[22] = ']';
    sub2[23] = '\\';
    sub2[24] = 'q';
    sub2[25] = 'w';

    // middle row
    sub2[26] = 'd';
    sub2[27] = 'f';
    sub2[28] = 'g';
    sub2[29] = 'h';
    sub2[30] = 'j';
    sub2[31] = 'k';
    sub2[32] = 'l';
    sub2[33] = ';';
    sub2[34] = '\'';
    sub2[35] = 'a';
    sub2[36] = 's';

    // bottom
    sub2[37] = 'c';
    sub2[38] = 'v';
    sub2[39] = 'b';
    sub2[40] = 'n';
    sub2[41] = 'm';
    sub2[42] = ',';
    sub2[43] = '.';
    sub2[44] = '/';
    sub2[45] = 'z';
    sub2[46] = 'x';


    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }

  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}