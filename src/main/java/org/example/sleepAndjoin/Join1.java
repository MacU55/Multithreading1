package org.example.sleepAndjoin;

public class Join1 {

    static int sum = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(()-> {
            sum = Join1.calculate();
        });
        t1.start();

        t1.join();
        // без t1.join(), результат был бы "calculate is finished, value= 0"
        // c join результат "calculate is finished, value= 45" - т.е. мы просим main поток подождать, не выполняться, пока не будет выполнен поток t1
        // пока  t1 не закончит выплнение, следующая строка "System.out.println("calculate is finished, value= " + sum);"- не будет запущена
        System.out.println("calculate is finished, value= " + sum);
    }

    public static int calculate() {
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += i;
        }
        return sum;
    }


}
