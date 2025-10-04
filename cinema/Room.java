package cinema;

public class Room {

    private final char[][] _seats;
    private final int _rows;
    private final int _rowsPerSeat;
    private final int _totalSeats;
    private int _purchasedTickets = 0;
    private int _currentIncome = 0;

    public enum SeatDisponibility{
        TAKEN('B'),
        AVAILABLE('S');

        private final char _sign;

        SeatDisponibility(char sign){
            this._sign = sign;
        }

        public char getSign(){
            return this._sign;
        }


    }

    public Room(int rows, int rowsPerSeat){
        this._rows = rows;
        this._rowsPerSeat = rowsPerSeat;
        this._totalSeats = rows * rowsPerSeat;
        this._seats = new char[rows][rowsPerSeat];
        generateRoom();
    }

    private void generateRoom(){
        for(int i = 0; i < this._rows; i++){
            for (int j = 0; j < this._rowsPerSeat; j++){
                this._seats[i][j] = 'S';
            }
        }
    }

    private int getTicketSale(int rowSelected){
        int income;
        if(this._totalSeats < 60){
            income =  10;
        }else{
            int half = this._rows / 2;
            income = rowSelected > half ? 8 : 10;
        }
        this._currentIncome += income;
        return income;
    }

    public int getTotalIncome(){
        if(this._totalSeats < 60){
            return _totalSeats * 10;
        }else{
            int half = this._rows / 2;
            return (this._rows - half) * 8 * this._rowsPerSeat + half * 10 * this._rowsPerSeat;
        }
    }

    public void displaySeats(){
        System.out.println("\nCinema:");
        System.out.print("  ");
        for(int i = 0; i < this._rowsPerSeat; i++){
            System.out.print(i + 1 + " ");
        }
        System.out.println();
        for(int i = 0; i < this._rows; i++){
            System.out.print(i+1);
            for (int j = 0; j < this._rowsPerSeat; j++){
                System.out.print(" " + this._seats[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    private void selectSeat(int rowSelected, int seatSelected){
        this._seats[rowSelected - 1][seatSelected - 1] = SeatDisponibility.TAKEN.getSign();
        this._purchasedTickets++;
    }

    public int get_currentIncome(){
        return this._currentIncome;
    }

    public void getStatistics(){
        System.out.println("Number of purchased tickets: " + this._purchasedTickets);
        System.out.printf("Percentage: %.2f%%\n", (this._purchasedTickets * 100.0 / this._totalSeats));
        System.out.println("Current income: $" + this.get_currentIncome());
        System.out.println("Total income: $" + this.getTotalIncome());
    }

    public boolean isBuyingTicket(int row, int seat){
        if(checkRows(row) && checkSeats(seat)){
            if(isAvailable(row, seat)){
                selectSeat(row, seat);
                System.out.printf("Ticket price: $%d\n", getTicketSale(row));
                return true;
            }else{
                System.out.println("That ticket has already been purchased!");
                return false;
            }
        }else{
            System.out.println("Wrong input!");
            return false;
        }
    }

    private boolean checkRows(int row){
        return row > 0 && row <= this._rows;
    }

    private boolean checkSeats(int seat){
        return seat > 0 && seat <= this._rowsPerSeat;
    }

    private boolean isAvailable(int row, int seat){
        return this._seats[row - 1][seat - 1] == SeatDisponibility.AVAILABLE.getSign();
    }

}
