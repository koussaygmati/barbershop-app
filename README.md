BarberShop App

BarberShop App is a modern web application designed to streamline the appointment management process for barber shops and their clients. The application allows clients to book appointments with ease, while enabling barbers to efficiently manage their schedules.

This project uses Angular for the frontend, Java Spring Boot for the backend, and MySQL for the database.

Features

Client registration with personal information and preferred haircut type.

Dynamic list of barber shops by city and location.

Book appointments in available time slots.

View scheduled appointments for a specific barber shop.

Real-time management of appointments for both clients and barbers.

User-friendly interface optimized for desktop and mobile devices.

Fully responsive and interactive forms.

Technologies Used

Frontend: Angular (Standalone Components, Reactive Forms)

Backend: Java Spring Boot (REST API, Controller-Service-Repository Architecture)

Database: MySQL (appointment and client management)

Communication: HTTP / RESTful API

Cross-Origin Support: Spring @CrossOrigin

Date Handling: Java LocalDateTime for appointments

Installation
Prerequisites

Node.js >= 18

Angular CLI >= 16

Java JDK >= 17

Maven >= 3.8

MySQL Server

Steps

Clone the repository:

git clone https://github.com/koussaygmati/barbershop-app.git
cd barbershop-app


Setup Backend:

cd backend
mvn clean install
mvn spring-boot:run


Setup Frontend:

cd frontend
npm install
ng serve


Open your browser at http://localhost:4200 to see the application.

Usage

Navigate to the registration page and create a client account.

Select your city to view available barber shops.

Choose a barber shop and click "See Appointments" to view existing bookings.

Pick a free date and time, then click "Book Appointment" to schedule.

Barbers can view the list of scheduled clients and manage appointments.

Database Structure
Clients Table
Column	Type	Description
id	INT	Primary key, auto-increment
first_name	VARCHAR(50)	Client first name
last_name	VARCHAR(50)	Client last name
city	VARCHAR(50)	Client city
email	VARCHAR(100)	Client email
phone	VARCHAR(30)	Client phone
age	INT	Client age
haircut_type	VARCHAR(50)	Preferred haircut type
created_at	TIMESTAMP	Record creation timestamp
Appointments Table
Column	Type	Description
id	INT	Primary key, auto-increment
client_id	INT	Foreign key referencing clients.id
salon	VARCHAR(100)	Barber shop name
barber	VARCHAR(100)	Barber name (optional)
appointment_date	DATETIME	Scheduled appointment date and time
created_at	TIMESTAMP	Record creation timestamp
API Endpoints
Clients

POST /api/clients/register – Register a new client.

Appointments

POST /api/appointments/book – Book a new appointment.

GET /api/appointments?salon={salonName} – Get appointments for a specific salon.

GET /api/appointments/all – Get all appointments.

Future Improvements

Add authentication and authorization for clients and barbers.

Integrate email or SMS notifications for upcoming appointments.

Implement a real-time calendar view for barbers.

Add ratings and reviews for barber shops.

Multi-language support for broader audience reach.

License

This project is licensed under the MIT License.