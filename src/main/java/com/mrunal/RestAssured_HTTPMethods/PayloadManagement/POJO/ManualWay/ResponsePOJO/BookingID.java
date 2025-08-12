package com.mrunal.RestAssured_HTTPMethods.PayloadManagement.POJO.ManualWay.ResponsePOJO;

import com.mrunal.RestAssured_HTTPMethods.PayloadManagement.POJO.ManualWay.RequestPOJO.Booking;
import com.mrunal.RestAssured_HTTPMethods.PayloadManagement.POJO.ManualWay.RequestPOJO.BookingDates;

public class BookingID {
    public Integer getBookingID() {
        return bookingID;
    }

    public void setBookingID(Integer bookingID) {
        this.bookingID = bookingID;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public BookingDates getBookingDates() {
        return bookingDates;
    }

    public void setBookingDates(BookingDates bookingDates) {
        this.bookingDates = bookingDates;
    }

    private Integer bookingID;
    private Booking booking;
    private BookingDates bookingDates;

}
