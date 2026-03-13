public class StackArray {
    int MAX_SIZE;
    int top;
    int stack [] ;

    //constructor=> method yang sma dengan nama class 
    //inisialilsasi atribut / variable
    //hanya dipanggil 1x saat pnciptaan objek

    public StackArray(int size){
        MAX_SIZE = size - 1;
        stack = new int [size];
        top = -1;
    }

    public void push(int value){
        if (top == MAX_SIZE){
            System.out.println("Tumpukan Sudah Penuh");
        }
        else {
            top = top + 1;
            stack[top] = value;
        }
    }

    public int pop(){
        if (isEmpty()){
            System.out.println("Tumpukan Kosong");
            return -1;
        }

        int value = stack[top];
        top = top -1;
        return value;

    }

    public boolean isEmpty(){
        return top == -1;
    }

    public void infoStack(){
        for(int i=0;i<=top;i++){
            System.out.print(stack[i] + " ");
        }

        System.out.println();
    }

}
