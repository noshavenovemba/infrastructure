properties([ 
    parameters ([
        string(name: 'TemplateVersion', defaultValue: '0.0.5', description: 'Which version of template to use'
        extendedChoice(
            description: ''
            type: 'PT_RADIO',
            name: 'Environment'
            value: 'dev, prod', 
            defaultValue: 'dev'
            ),
        extendedChoice(
            description: '',
            type: 'PT_RADIO',
            name: 'Account',
            value: 'qa, prod', defaultValue: 'qa'
            ),
        extendedChoice( 
            description: '',
            type: 'PT_RADIO', 
            name: 'Region',
            value: 'eu-west-1,us-east-1', defaultValue: 'eu-west-1'
        ),
        extendedChoice(
            description: '',
            type: 'PT_RADIO',
            name: 'Cluster',
            value: 'main',
            defaultValue: 'main'
        )
        extendedChoice (
            description: 'Re-create',
            type: 'PT_RADIO', 
            name: 'Action'
            value: 'Create, Re-create, Re-apply, Destroy', 
            defaultValue: 'Create'
        ),
        extendedChoice(
            description: '',
            type: 'PT_CHECKBOX',
            name: 'Elements',
            value: 'cluster, namespace, endpoint-nlb, bac, service-account',
            multiSelectDelimiter: ',',
            defaultValue: 'cluster',
            visibleItemCount: '10'
        ),
        string (name: 'Applications' , defaultValue: 'knowledge-management', description: 'List of applications divided by comma')
    ])
])

