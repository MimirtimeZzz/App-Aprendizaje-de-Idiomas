import json

with open(r'C:\Users\Administrador\Downloads\App Aprendizaje de Idiomas.mdj', 'r', encoding='utf-8') as f:
    data = json.load(f)

def find_class_details(obj, class_name, details=None):
    if details is None:
        details = {'attributes': [], 'methods': []}

    if isinstance(obj, dict):
        if obj.get('_type') == 'UMLClass' and obj.get('name') == class_name:
            if 'attributes' in obj:
                for attr in obj['attributes']:
                    details['attributes'].append({
                        'name': attr.get('name', ''),
                        'type': attr.get('type', 'unknown'),
                        'visibility': attr.get('visibility', 'public')
                    })
            if 'operations' in obj:
                for op in obj['operations']:
                    details['methods'].append({
                        'name': op.get('name', ''),
                        'return': op.get('returnType', 'void')
                    })
            return details

        for v in obj.values():
            result = find_class_details(v, class_name, details)
            if result and (result['attributes'] or result['methods']):
                return result
    elif isinstance(obj, list):
        for item in obj:
            result = find_class_details(item, class_name, details)
            if result and (result['attributes'] or result['methods']):
                return result

    return details

classes = ['Usuario', 'Tarjeta', 'Mazo', 'SistemaRepeticionEspaciada', 'SesionEstudio', 'EjercicioEscucha', 'ProgresoUsuario', 'EstadisticasSemanal', 'Notificacion']

for cls_name in classes:
    details = find_class_details(data, cls_name)
    print(f'\n=== {cls_name} ===')
    if details['attributes']:
        print('Atributos:')
        for attr in details['attributes']:
            print(f"  - {attr['name']}: {attr['type']} ({attr['visibility']})")
    if details['methods']:
        print('Metodos:')
        for method in details['methods']:
            print(f"  - {method['name']}: {method['return']}")
    if not details['attributes'] and not details['methods']:
        print('  (vacio)')
