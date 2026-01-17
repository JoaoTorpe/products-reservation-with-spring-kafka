import http from 'k6/http';
import { check, sleep } from 'k6';

export let options = {
  stages: [
    { duration: '30s', target: 10 },
    { duration: '1m', target: 100 },
    { duration: '30s', target: 0 },
  ],
};


export default function () {

  const payload =  JSON.stringify({
    selectedItems:[
        new Item(2, 2),
        new Item(3, 1)
    ],
    userId: 123
  });

  const headers = { 'Content-Type': 'application/json' };

  const res = http.post('http://localhost:8081/orders', payload, { headers });
  check(res, {
    'status é 200': (r) => r.status === 200,
  });
  sleep(1);
}


  class Item {
    constructor(itemId, quantity) {
      this.itemId = itemId;
      this.quantity = quantity;
    }
  }

