export interface Order {
  id?: number;
  client: Client;
  items: ProductIdQuantity[];
  status?: string;
  total?: number;
}

export interface Client {
  nom: string;
  prenom: string;
  email: string;
}

export interface ProductIdQuantity {
  productId: number;
  quantity: number;
}
