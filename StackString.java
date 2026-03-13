public class StackString {
    int MAX_SIZE;
    int top;
    String stack [] ;

    //constructor=> method yang sma dengan nama class 
    //inisialilsasi atribut / variable
    //hanya dipanggil 1x saat pnciptaan objek

    public StackString(int size){
        MAX_SIZE = size - 1;
        stack = new String [size];
        top = -1;
    }

    public void push(String value){
        if (top == MAX_SIZE){
            System.out.println("Tumpukan Sudah Penuh");
        }
        else {
            top = top + 1;
            stack[top] = value;
        }
    }

    public String pop(){
        if (isEmpty()){
            System.out.println("Tumpukan Kosong");
            return "";
        }

        String value = stack[top];
        top = top -1;
        return value;

    }

    public boolean isEmpty(){
        return top == -1;
    }

    public String infoStack(){
        String words = "";
        for(int i=0;i<=top;i++){
            System.out.print(stack[i] + " ");
        }
        return words;

        
    }

}
    

