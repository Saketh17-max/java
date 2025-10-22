//Program of Producer and consumer
class Buffer{
	int data;
	boolean hasdata=false;
	public synchronized void produce(int value){
		while(hasdata){
			try{
				wait();
			}catch(InterruptedException e){
				System.out.println(e);
			}
		}	
			data=value;
			hasdata=true;
			System.out.println("Produced: "+data);
			notify();
	}
	public synchronized void consume(){
		while(!hasdata){
			try{
				wait();
			}catch(InterruptedException e){
				System.out.println(e);
			}
		}
			System.out.println("Consumed: "+data);
			hasdata=false;
			notify();
	}
}
class Producer extends Thread{
	Buffer b;
	Producer(Buffer b){
		this.b=b;
	}
	public void run(){
		for(int i=1;i<=5;i++){
			b.produce(i);
			try{
				Thread.sleep(500);
			}catch(InterruptedException e){
				System.out.println(e);
			}
		}
	}				
}
class Consumer extends Thread{
	Buffer b;
	Consumer(Buffer b){
		this.b=b;
	}
	public void run(){
		for(int i=1;i<=5;i++){
			b.consume();
			try{
				Thread.sleep(1000);
			}catch(InterruptedException e){
				System.out.println(e);
			}
		}								
	}			
}
public class ProducerConsumerDemo{
	public static void main(String args[]){
		Buffer b=new Buffer();
		Producer p=new Producer(b);
		Consumer c=new Consumer(b);
		p.start();
		c.start();
	}
}





			
		
