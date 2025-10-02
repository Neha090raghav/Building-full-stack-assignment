# Building Management Frontend

## Project Setup
1. Clone repository
2. Install dependencies: `npm install`
3. Run development server: `npm run dev`

## Backend Connection
- Backend URL: `http://localhost:8081`
- Endpoints:
  - `/auth/login`
  - `/auth/signup`
  - `/api/building/buildings`
  - `/api/building/buildings/{id}/apartments`
  - `/api/building/buildings/{id}/common-rooms`
  - `/api/building/buildings/{id}/rooms/status`

## Page Flow & Role Permissions
Login / Signup → Dashboard  
- Admin: Full access to buildings, apartments, common rooms, user management  
- User: Access only own apartments and rooms  

**Permissions Summary**

| Role  | Actions |
|-------|---------|
| Admin | Manage buildings, apartments, common rooms, users |
| 

**Assumptions**
- Max rooms per apartment not defined
- Users cannot modify common rooms
- Errors displayed as alerts in frontend
