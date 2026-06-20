let student = {name: "Bindhu", age : 18};
let details = {city: "Hyderabad", course: "Ph.D"};
let fullDetails = { ... student, ...details };
console.log(fullDetails);