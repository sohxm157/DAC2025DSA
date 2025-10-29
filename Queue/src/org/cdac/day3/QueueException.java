package org.cdac.day3;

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
