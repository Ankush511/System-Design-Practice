<h2> Requirements: </h2>

- `Vehicle` arrives at `Entry gate`.
- Based on Vehicle Type, it will be directed to the appropriate `parking spot`.
- Interviewer can ask for flexibility in choosing the `parking strategy`(like random, priority-based, etc.)
- Parking lot can have multiple `parking levels`
- Concurrency should be handled properly to avoid any conflicts.
- If parking spot is available, `Ticket` should be generated for particular vehicle.
- Ticket can have: Vehicle number, Entry time, Level, Spot number
- At `Exit gate` the cost computation should be done
- Cost can be based on the duration of parking and vehicle type or a fixed amount
- `Payment` will be made against the parking ticket at the Exit gate and the parking spot will be freed up again.


<h3>Major objects from the above requirements:</h3>

- Vehicle
- Parking Spot
- Parking level
- Entry gate
- Exit gate
- Ticket
- Payment