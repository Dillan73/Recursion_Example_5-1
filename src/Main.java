//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    int count = 0;
    public static void main(String[] args) {
        new Main();

    }

    public Main(){
        //method(1, 0, 0); //this runs from 1,0,0 to 3,3,3
        reverse(3, 3, 3); //this runs from 3,3,3 to 1,0,0
        System.out.println("I got " + count + " total boards.");
    }

    public void method(int c0, int c1, int c2){
        if(c0>3){
            return;
        }
        System.out.println("[" + c0 +", " + c1 + ", " + c2 + "]");
        count++;
        c2++;
        if(c2>c1){
            c1++;
            c2 = 0;
            if(c1>c0){
                c1 = 0;
                c0++;
            }
        }
        method(c0, c1, c2);
    }

    public void reverse(int c0, int c1, int c2){
        if(c0 == 0){
            return;
        }
        System.out.println("[" + c0 +", " + c1 + ", " + c2 + "]");
        count++;
        c2--;
        if(c2<0){
            c1--;
            if(c1<0){
                c0--;
                c1 = c0;
            }
            c2 = c1;
        }
        reverse(c0, c1, c2);
    }


}