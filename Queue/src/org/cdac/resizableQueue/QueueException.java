package org.cdac.resizableQueue;

 class QueueIsFullException extends Exception {
	 public QueueIsFullException(String message) {
		 super(message);
	 }
}
 
 class QueueIsEmptyException extends Exception{
	 public QueueIsEmptyException(String message) {
		 super(message);
	 }
 }
