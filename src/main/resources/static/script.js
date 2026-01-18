const laneEl = document.getElementById('lane');

function startSimulation() {
    document.getElementById('welcome').style.display = 'none';
    document.getElementById('simulation').style.display = 'block';
}

// Fetch simulation status every second
setInterval(fetchStatus, 1000);

function fetchStatus() {
    fetch('/api/traffic/status')
        .then(res => res.json())
        .then(data => {
            updateTrafficLight(data.signal);
            updateVehicles(data.vehicles);
        });
}

function updateTrafficLight(signal) {
    const lights = document.querySelectorAll('.light');
    lights.forEach(light => {
        if (light.dataset.color === signal) {
            light.classList.add('active');
        } else {
            light.classList.remove('active');
        }
    });
}

function updateVehicles(vehicleArray) {
    vehicleArray.forEach(vehicle => {
        let vehicleEl = document.getElementById(vehicle.id);

        if (!vehicleEl) {
            vehicleEl = document.createElement('div');
            vehicleEl.id = vehicle.id;
            vehicleEl.classList.add('vehicle', vehicle.type);
            laneEl.appendChild(vehicleEl);
            
        }


        vehicleEl.style.transform = `translateX(${vehicle.position * 60}px) scale(1)`;

    });
}


// Manual traffic light change
function changeSignal() {
    fetch('/api/traffic/signal/next', { method: 'POST' });
}

// Add a vehicle
function addVehicle(type) {
    fetch(`/api/traffic/vehicle/add?type=${type}`, { method: 'POST' });
}
