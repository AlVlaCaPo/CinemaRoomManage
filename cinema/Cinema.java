package cinema;

import java.util.Scanner;

public class Cinema {

    public static void main(String[] args) {
        // Write your code here
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int rows = scanner.nextInt();
        System.out.println("Enter the number of seats in each row:");
        int rowsPerSeat = scanner.nextInt();
        Room room = new Room(rows, rowsPerSeat);

        //Menu de interaccion
        String menu = """
                \n1. Show the seats
                2. Buy a ticket
                3. Statistics
                0. Exit
                """;

        while(true){

            System.out.print(menu);
            int choice = scanner.nextInt();
            switch (choice){
                case 1:
                    room.displaySeats();
                    break;
                case 2:
                    while(true){
                        System.out.println("Enter a row number:");
                        int rowSelected = scanner.nextInt();
                        System.out.println("Enter a seat number in that row:");
                        int seatSelected = scanner.nextInt();
                        if(room.isBuyingTicket(rowSelected, seatSelected)) break;
                    }
                    break;
                case 3:
                    room.getStatistics();
                    break;
                case 0:
                    System.exit(0);
                    break;

            }

        }
    }
}