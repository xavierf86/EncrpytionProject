class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

  }
String encode(String txt){
    String bld="";
    int ascii;
    char ch='\0';

    for(int x=0; x<=txt.length()-1;x++){
      ch=txt.charAt(x);
      ascii=(int)ch;

      if (ascii == 96){
        ascii = 50;
      }
      else if (ascii >= 49 && ascii <= 55){
        ascii += 2;
      }
      else if (ascii == 56){
        ascii = 48;
      }
      else if (ascii == 57){
        ascii = 45;
      }
      else if (ascii == 48){
        ascii = 61;
      }

      // For the lowercase letters
      else if (ascii >= 113 && ascii <= 121){
        ascii += 2;
      }
      else if (ascii == 122){
        ascii = 91;
      }


