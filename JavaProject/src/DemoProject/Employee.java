//package DemoProject;
//
//class MyThread extends Thread {
//
//	public void run() {
//
//		for (int i = 1; i <= 5; i++) {
//			System.out.println(getName() + " : " + i);
//			Thread.yield();
//		}
//	}
//}
//
//class UserDetails extends Thread {
//
//	public void run() {
//		try {
//			for (int i = 0; i <= 10; i++) {
//				System.out.println("first :" + i);
//				Thread.sleep(1000);
//			}
//
//		} catch (Exception ex) {
//			ex.printStackTrace();
//		}
//
//	}
//
//}
//
//class EmployeeDetails extends Thread {
//	public void run() {
//		try {
//			for (int i = 0; i <= 10; i++) {
//				System.out.println("Second :" + i);
//				Thread.sleep(1000);
//			}
//
//		} catch (Exception ex) {
//			ex.printStackTrace();
//		}
//	}
//
//}
//
//public class Employee {
//
//	public static void main(String[] args) throws Exception {
//
//		System.out.println("Welcome");
//
//		EmployeeDetails obj1 = new EmployeeDetails();
//
//		UserDetails obj2 = new UserDetails();
//
//		obj1.start();
//		obj1.join();
//		obj2.start();
//		
//
//		MyThread MyThread1 = new MyThread();
//		MyThread MyThread2 = new MyThread();
//
//		MyThread1.setName("Thread-1");
//
//		MyThread1.start();
//
//		MyThread2.setName("Thread-2");
//		MyThread2.start();
//
//	}
//
//}

//package DemoProject;
//public class Employee extends Thread {
//	
//	public void run() {
//
//        try {
//            System.out.println("Thread is sleeping...");
//            Thread.sleep(1000);
//        } catch (InterruptedException e) {
//            System.out.println("Thread Interrupted!");
//        }
//    }
//
//	public static void main(String[] args) throws Exception {
//		Employee obj1=new Employee();
//		System.out.println(obj1.isAlive()); // false
//        obj1.start();
//        System.out.println(obj1.isAlive());
//		
//		obj1.interrupt();
//		
//		Object obj = new Object();
//
//        synchronized (obj) {
//
//            System.out.println("Waiting for 3 seconds...");
//
//            obj.wait(3000); // Waits for 3 seconds
//
//            System.out.println("Thread resumed");
//        }
//	}
//}
//package DemoProject;
//class Shared {
//
//    public synchronized void waitMethod() {
//
//        try {
//            System.out.println(Thread.currentThread().getName() + " is waiting...");
//            wait();
//            System.out.println(Thread.currentThread().getName() + " resumed.");
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public synchronized void notifyMethod() {
//
//        System.out.println("Calling notify()");
//        notify();
//    }
//}
//
//public class Employee {
//
//    public static void main(String[] args) {
//
//        Shared obj = new Shared();
//
//        Thread t1 = new Thread(() -> obj.waitMethod(), "Thread-1");
//
//        Thread t2 = new Thread(() -> {
//
//            try {
//                Thread.sleep(2000);
//            } catch (Exception e) {
//            }
//
//            obj.notifyMethod();
//
//        });
//
//        t1.start();
//        t2.start();
//    }
////}
//package DemoProject;
//
//class Shared {
//
//    public synchronized void waitMethod() {
//
//        try {
//            System.out.println(Thread.currentThread().getName() + " is waiting...");
//            wait();
//            System.out.println(Thread.currentThread().getName() + " resumed.");
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public synchronized void notifyAllMethod() {
//
//        System.out.println("Calling notifyAll()");
//        notifyAll();
//    }
//}
//
//public class Employee {
//
//    public static void main(String[] args) {
//
//        Shared obj = new Shared();
//
//        Thread t1 = new Thread(() -> obj.waitMethod(), "Thread-1");
//        Thread t2 = new Thread(() -> obj.waitMethod(), "Thread-2");
//        Thread t3 = new Thread(() -> obj.waitMethod(), "Thread-3");
//
//        t1.start();
//        t2.start();
//        t3.start();
//
//        new Thread(() -> {
//
//            try {
//                Thread.sleep(2000);
//            } catch (Exception e) {
//            }
//
//            obj.notifyAllMethod();
//
//        }).start();
//    }
//}
//package DemoProject;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//public class Employee {
//
//    public static void main(String[] args) {
//
//        ExecutorService executor = Executors.newSingleThreadExecutor();
//
//        executor.execute(() -> {
//            System.out.println("Task is executing...");
//        });
//
//        executor.shutdown();
//    }
//}

package DemoProject;
import java.util.concurrent.*;

public class Employee {

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<String> future = executor.submit(() -> {
            return "Task Completed";
        });

        System.out.println(future.get());

        executor.shutdown();
    }
}

