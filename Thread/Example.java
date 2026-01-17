class Example{
    public static void main(String args[]){
        Task task = new Task(); //object creation state
        MyThread ramesh = new MyThread(task);
        ramesh.start();
        task.printNumber("main");
    }
}
class MyThread extends Thread{
    Task task;
    MyThread(Task task){
        this.task = task;
    }
    @Override
    public void run(){
        Thread.currentThread().setName("ramesh");
        task.printNumber("ramesh");
    }
}

//Synchronization
class Task{
    public synchronized void printNumber(String threadName){
        for(int i = 0; i <= 10 ; i++){
            System.out.println(threadName+ " : "+i);
        }
    }
}
//Unsynchronization
// class Task{
//     public void printNumbers(String threadName){
//         for(int i = 0; i <= 10; i++){
//             System.out.println(threadName+" : "+i);
//         }
//     }
// }