package Task;
import java.util.*;
public class Threading {
	    public static void main(String[] args) throws InterruptedException {
	        DownloadThread d = new DownloadThread();
	        ProcessThread p= new ProcessThread();

	        d.start();
	        p.start();
	    }
	}


class DownloadThread extends Thread {
	public void run() {
		try {
			for (int i = 0; i < 5; i++) {
	                System.out.println("Downloading...");
	                Thread.sleep(1000);
	            }
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }
	}
class ProcessThread extends Thread {
	public void run() {
		try {
			for (int i = 0; i < 3; i++) {
	                System.out.println("Processing...");
	                Thread.sleep(2000);
	            }
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }
	}

	

