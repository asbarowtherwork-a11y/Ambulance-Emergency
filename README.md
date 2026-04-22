# Ambulance Emergency Website

## Project Description
This project helps users find nearby hospitals during emergencies using live location and OpenStreetMap.

## Features
- Live user location detection
- Find nearby hospitals
- Display hospitals on map
- Emergency call button
- OpenStreetMap integration
- Spring Boot backend
- Leaflet.js map integration

## How The System Works

1. User opens the website
2. Browser asks for location permission
3. User allows location access
4. Application fetches latitude and longitude
5. Spring Boot backend calls OpenStreetMap Overpass API
6. Nearby hospitals are fetched
7. Hospitals are displayed on the map
8. User can directly call ambulance services


## Technologies Used
- Java
- Spring Boot
- HTML
- CSS
- JavaScript
- Leaflet.js
- OpenStreetMap API


## Home Page
![Home Page](images/HomePage.png)

## Why This Project?

Although services like Google Maps and emergency numbers (108/112) already exist, people may still face delays during emergencies due to panic, manual searching, or difficulty finding nearby hospitals quickly.

This project simplifies emergency assistance by:
- Detecting the user’s live location
- Showing nearby hospitals instantly
- Providing quick ambulance call access

The goal is to make emergency medical help faster and easier during critical situations.

## Future Improvements
- Offline support during poor internet connectivity
- Live ambulance tracking and real-time driver location
- User authentication and admin dashboard
- Real-time emergency alerts and ambulance booking
- Multi-language support
- AI-powered first-aid and emergency assistance chatbot
- Voice-enabled emergency assistant