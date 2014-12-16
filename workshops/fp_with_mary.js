
// average height


var people = [
  {'name': 'Mary', 'height': 160},
  {'name': 'Isla', 'height': 80},
  {'name': 'Sam'}
]
 
// """
// height_total = 0
// height_count = 0
// for person in people:
//     if 'height' in person:
//         height_total += person['height']
//         height_count += 1

// if height_count > 0:
//     average_height = height_total / height_count # => 120
// """

function av_height(people){
  var people_with_height = people.filter(function(person){
    return person.hasOwnProperty('height');
  });
  var total_height = people_with_height.reduce(function(prev, curr, i, arr){
    return prev + curr; 
  }, 0);
  return total_height/people_with_height.length;
};



//

function zero(str){
  return str[0] === 0;
}

function one(str){
  return str[0] === 1;
}

function rule_seq(str, rules){

  var res = _.first(rules)(_.);
  
  if (str.length === 0){ // end base case
    return (str[i]);
  } else {
    if (_.first(rules)(_.first(str))){
     return rule_seq(_.rest(str),_.rest(rules));       
    } else {
      return;
    }

  }
};


var bands = [{'name': 'sunset rubdown', 'country': 'UK', 'active': False},
         {'name': 'women', 'country': 'Germany', 'active': False},
             {'name': 'a silver mt. zion', 'country': 'Spain', 'active': True}];

// fns = [
//   function(band){
//     return assoc(band, 'country', "Canada");
//   },
//   function(band())
    
 
// function strip_punctuation_from_name(band):
//     return assoc(band, 'name', band['name'].replace('.', ''))
 
// function capitalize_names(band):
//     return assoc(band, 'name', band['name'].title())
// ]

function pipeline_each(objs, fns){
  if (fns.length === 1){
    return _.first(fns)(objs);
  } else {
    return _.first(fns)(pipeline_each(objs, _.rest(fns)));
  }
};
